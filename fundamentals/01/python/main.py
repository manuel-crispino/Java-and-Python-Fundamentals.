import sys 


def censor_vowels(s: str) -> str:
	new_s = s.lower()
	for i in new_s: 
		if i in "aeiou":
			print("vowels detected")
			rules = new_s.maketrans("aeiou", "*****")
			res = new_s.translate(rules);
			return res
	return "no vowels dected"

if __name__ == "__main__":
	if len(sys.argv) > 1:
		arg = sys.argv[1]
		res = censor_vowels(arg)
		print(res)	
	else:
		print("no args passed")

		
