class Singleton:
    __instance = None

    # In python consider this method as the 'getInstance'
    def __new__(cls):
        if cls.__instance is None:
            cls.__instance = super().__new__(cls)
            cls.__instance.value = None

        return cls.__instance

    def getValue(self) -> str:
        return self.value

    def setValue(self, value: str):
        self.value = value
