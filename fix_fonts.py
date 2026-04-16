import re

path = r'c:\Users\jfrce\Clima-API\app\src\main\res\layout\activity_main.xml'
with open(path, 'r', encoding='utf-8') as f:
    content = f.read()

content = content.replace('@font/outfit_bold', 'sans-serif-medium')
content = content.replace('@font/outfit_regular', 'sans-serif')

with open(path, 'w', encoding='utf-8') as f:
    f.write(content)

print("Font replacement done successfully")
