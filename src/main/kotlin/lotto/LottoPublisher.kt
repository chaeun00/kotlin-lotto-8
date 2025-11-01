package lotto

import camp.nextstep.edu.missionutils.Randoms

object LottoPublisher {
    fun publish(money: Int): List<Lotto> {
        val lottoCounts = money / 1000

        return List(lottoCounts) {
            createLotto()
        }
    }

    private fun createLotto(): Lotto {
        return Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6))
    }
}