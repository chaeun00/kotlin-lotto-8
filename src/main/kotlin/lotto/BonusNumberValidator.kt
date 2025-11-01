package lotto

object BonusNumberValidator {
    fun validate(input: String?, lotto: Lotto): Int {

        val bonusNumber = input?.toIntOrNull()
            ?: throw IllegalArgumentException("[ERROR] 보너스 번호는 숫자를 입력해야 합니다.")

        require(bonusNumber in 1..45) { "[ERROR] 보너스 번호는 1 이상 45 이하의 정수를 입력해야 합니다." }

        require(!lotto.contains(bonusNumber)) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }

        return bonusNumber
    }
}