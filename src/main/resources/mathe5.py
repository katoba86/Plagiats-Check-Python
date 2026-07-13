def gerade(z):
    # Prüft, ob z gerade ist
    return z % 2 == 0

def berechne_fakultaet(x):
    # Berechnet die Fakultät von x rekursiv
    if x == 0:
        return 1
    else:
        return x * berechne_fakultaet(x - 1)

def sum_up_to(m):
    # Berechnet die Summe der Zahlen von 1 bis m
    result = 0
    for i in range(1, m + 1):
        result += i
    return result

def fib(n):
    # Berechnet die n-te Fibonacci-Zahl rekursiv
    if n <= 1:
        return n
    else:
        return fib(n - 1) + fib(n - 2)