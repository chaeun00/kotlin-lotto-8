package lotto

object WinningNumberValidator {
    fun validate(input: String?): Lotto {
        require(!input.isNullOrBlank()) { "[ERROR] 당첨 번호를 입력해야 합니다."}

        val numberStrings = input.split(",")

        val numbers: List<Int>
        try {
            numbers = numberStrings.map { it.trim().toInt() }
        } catch (e: NumberFormatException) {
            throw IllegalArgumentException("[ERROR] 당첨 번호는 공백 없는 숫자만 입력해야 합니다.")
        }

        return Lotto(numbers)
    }
}