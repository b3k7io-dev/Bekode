"""Fast checks for the light app profile, independent of Android SDK and Gradle."""
from pathlib import Path
import unittest
import xml.etree.ElementTree as ET

MAIN = Path(__file__).resolve().parents[1] / 'app/src/main'
APP = MAIN / 'java/com/bekode/app'
ANDROID = '{http://schemas.android.com/apk/res/android}'


class LiteProfileTest(unittest.TestCase):
    def test_no_bot_service_or_boot_receiver(self):
        manifest = ET.parse(MAIN / 'AndroidManifest.xml')
        components = [n.get(ANDROID + 'name', '') for n in manifest.findall('application/*')]
        self.assertFalse([c for c in components if '.telegram.' in c])
        self.assertFalse((APP / 'telegram').is_dir())
        self.assertNotIn('TELEGRAM', (APP / 'ui/settings/SettingsNavigation.kt').read_text())

    def test_no_digital_assistant_but_attachment_ocr_remains(self):
        manifest = (MAIN / 'AndroidManifest.xml').read_text()
        self.assertNotIn('BIND_VOICE_INTERACTION', manifest)
        self.assertNotIn('.assistant.', manifest)
        self.assertFalse((MAIN / 'res/xml/harness_assistant.xml').exists())
        self.assertFalse((APP / 'assistant').exists())
        tools = (APP / 'core/ChatExperience.kt').read_text()
        self.assertNotIn('"read_screen"', tools)
        self.assertIn('"view_image_ocr"', tools)
        self.assertNotIn('ReadScreenTool', (APP / 'HarnessApp.kt').read_text())

    def test_no_rumble(self):
        manifest = ET.parse(MAIN / 'AndroidManifest.xml')
        permissions = {node.get(ANDROID + 'name') for node in manifest.findall('uses-permission')}
        self.assertNotIn('android.permission.VIBRATE', permissions)
        for path in ('data/Rumble.kt', 'ui/common/Rumble.kt', 'ui/chat/RumbleDirector.kt', 'ui/settings/RumbleSection.kt'):
            self.assertFalse((APP / path).exists(), path)
        for path in ('data/SettingsRepository.kt', 'ui/chat/ChatScreen.kt', 'ui/settings/AgentSettingsCatalog.kt'):
            self.assertNotIn('rumble', (APP / path).read_text().lower(), path)
        self.assertFalse(list((MAIN / 'res').rglob('chat_rumble_strings.xml')))

    def test_no_embedded_router(self):
        self.assertFalse((APP / 'router').exists())
        self.assertFalse((APP / 'ui/settings/NineRouterSection.kt').exists())
        for name in ('HarnessApp.kt', 'MainActivity.kt', 'ui/settings/SettingsNavigation.kt'):
            self.assertNotRegex((APP / name).read_text(), r'(?i)nine_?router')
        for values in (MAIN / 'res').glob('values*'):
            self.assertFalse((values / 'nine_router_strings.xml').exists())

    def test_chat_labels_are_independent_of_remote_control(self):
        for values in (MAIN / 'res').glob('values*'):
            with self.subTest(locale=values.name):
                strings = ET.parse(values / 'strings.xml').findall('string')
                names = {node.get('name') for node in strings if node.text}
                self.assertFalse([k for k in names if 'telegram' in k])
                for suffix in ('new_chat', 'copy_code', 'plan', 'act'):
                    self.assertIn('chat_label_' + suffix, names)


if __name__ == '__main__':
    unittest.main()
