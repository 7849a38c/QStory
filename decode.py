import sys

key = b"suzhelan"

def decode(s):
    parts = s.split("~")
    out = bytearray()
    for i, p in enumerate(parts):
        bin_str = "".join('0' if c == '喵' else '1' for c in p)
        val = int(bin_str, 2)
        out.append(val ^ key[i % len(key)])
    try:
        return out.decode('utf-8')
    except Exception as e:
        return out

if __name__ == "__main__":
    for arg in sys.argv[1:]:
        print(decode(arg))
