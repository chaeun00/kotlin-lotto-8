package lotto

object MoneyValidator {
    fun validate(input: String?): Int {
        val number = input?.toIntOrNull()
            ?: throw IllegalArgumentException("[ERROR] 구입 금액은 숫자를 입력해야 합니다.")

        require(number % 1000 == 0) { "[ERROR] 구입 금액은 1000 단위의 숫자를 입력해야 합니다." }

        require(number > 0) { "[ERROR] 구입 금액은 양수를 입력해야 합니다." }

        return number
    }
}