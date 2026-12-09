from utils.lib import *

if __name__ == "__main__":
    assert ft_count_placeholders("Ciao %s!") == 1
    assert ft_count_placeholders("Nome: %s, Eta: %d, Hex: %x") == 3
    assert ft_count_placeholders("Sconto 50%% su %s") == 1
    assert ft_count_placeholders("Nessun segnaposto") == 0
    assert ft_count_placeholders("Errore finale %") == -1
    assert ft_count_placeholders(None) == -1
    print("\033[32mEx00: OK [100/100]\033[0m")

