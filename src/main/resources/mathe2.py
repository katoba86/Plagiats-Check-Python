def berechne_fakultaet(x):
    # Berechnet die Fakultät von x iterativ
    ergebnis = 1
    for i in range(1, x + 1):
        ergebnis *= i
    return ergebnis

def fib(n):
    # Berechnet die n-te Fibonacci-Zahl iterativ
    a, b = 0, 1
    for _ in range(n):
        a, b = b, a + b
    return a

def gerade(z):
    # Prüft, ob z gerade ist
    return z % 2 == 0