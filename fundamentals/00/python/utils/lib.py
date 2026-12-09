
def ft_count_placeholders(fmt: str | None) -> int:

	if (fmt == None):
		return (-1)

	f_len: int = len(fmt)
	i: int = 0
	count: int = 0
	while i < f_len:
		if i+1 != f_len:
			if _check(fmt[i], fmt[i + 1]):
				count += 1
		if fmt[i] == "%" and i + 1 == f_len:
			return -1

		i += 1

	return count 

def _check(x: str , y: str )-> bool:
	if x == "%": 
		if y in "sdxcf":
			return True
	return False
