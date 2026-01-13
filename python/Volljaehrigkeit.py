def ist_volljaehrig(alter):
    if alter >= 18:
        return True
    else:
        return False
    
alter = int(input("Bitte geben Sie Ihr Alter ein: "))
if ist_volljaehrig(alter):
    print("Sie sind volljaehrig.")
else:
    print("Sie sind minderjaehrig.")

