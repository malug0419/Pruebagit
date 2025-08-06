class Vehiculo:
    def __init__(self, marca, modelo):
        self.marca = marca
        self.modelo = modelo

    def mostrar_info(self):
        print(f"Este vehículo es un {self.marca} modelo {self.modelo}.")

# Crear una instancia de la clase
mi_vehiculo = Vehiculo("Toyota", "Corolla")

# Llamar al método que imprime la información
mi_vehiculo.mostrar_info()
