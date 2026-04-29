import random

with open('test.txt', 'w') as f:
	f.write('20000\n')
	f.write('18\n')
	for i in range(20000):
			f.write(str(random.randint(-100, 100)) + '\n')