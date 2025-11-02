package lotto

import camp.nextstep.edu.missionutils.Randoms

object LottoPublisher {
    fun publish(lottoCount: Int): List<Lotto> {
        return List(lottoCount) {
            createLotto()
        }
    }

    private fun createLotto(): Lotto {
        return Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6))
    }
}