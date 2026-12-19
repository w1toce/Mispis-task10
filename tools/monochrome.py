from PIL import Image
from pathlib import Path
for p in [*Path('uml').glob('*.png'),*Path('docs').glob('*.png')]:
 im=Image.open(p).convert('RGBA')
 base=Image.new('RGB',im.size,'white')
 base.paste(im,mask=im.getchannel('A'))
 bw=base.convert('L').point(lambda x:255 if x>157 else 0,'1')
 bw.save(p)
 print(p,bw.size,bw.getcolors())
