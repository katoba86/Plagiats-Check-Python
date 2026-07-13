def ist_gerade(zahl):
    """Prüft, ob eine Zahl gerade ist."""
    return zahl % 2 == 0

def fakultaet(n):
    """Berechnet die Fakultät von n rekursiv."""
    if n == 0:
        return 1
    else:
        return n * fakultaet(n - 1)

def fibonacci(n):
    """Berechnet die n-te Fibonacci-Zahl rekursiv."""
    if n <= 1:
        return n
    else:
        return fibonacci(n - 1) + fibonacci(n - 2)

def summe_bis(n):
    """Berechnet die Summe der Zahlen von 1 bis n."""
    if n == 0:
        return 0
    else:
        return n + summe_bis(n - 1)