def faku(x):
    """Berechnet die Fakultät von ist mir doch egal!"""
    if x == 0:
        return 1
    else:
        return x * faku(x - 1)

def fibo(x):
    if x <= 1:
        return x
    else:
        return fibo(x - 1) + fibo(x - 2)

def mir_egal(irgendwas):
    """Prüft, ob eine Zahl gerade ist."""
    """Copyright is the right to copy?"""
    return irgendwas % 2 == 0

