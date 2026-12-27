class Solution:
    def trafficSignal(self, timer: int) -> str:
        signal="Green" if timer==0 else "Orange" if timer==30 else "Red" if timer>30 and timer<=90 else "Invalid"
        return signal