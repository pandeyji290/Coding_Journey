lass Solution {
    fun largestAltitude(gain: IntArray): Int {
        var current=0
        var maxAltitude=0
        for(i in gain.indices){
            current=current+gain[i]
            maxAltitude=maxOf(maxAltitude,current)
        }
        return maxAltitude
    }
}