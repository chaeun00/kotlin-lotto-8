package lotto

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }

        require(numbers.size == numbers.toSet().size) { "[ERROR] 로또 번호에 중복된 숫자가 있으면 안 됩니다." }

        require(numbers.all { it in 1..45 }) { "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다." }
    }

    // TODO: 추가 기능 구현
    fun contains(number: Int): Boolean {
        return number in numbers
    }

    fun getMatchCount(otherLotto: Lotto): Int {
        return this.numbers.intersect(otherLotto.numbers).size
    }

    fun getNumbers(): List<Int> {
        return numbers
    }
}
