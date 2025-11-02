package lotto

import camp.nextstep.edu.missionutils.Console

private const val LOTTO_PRICE = 1000

private fun getValidMoney(): Int {
    try {
        println("구입금액을 입력해 주세요.")
        val input = Console.readLine()
        return MoneyValidator.validate(input)

    } catch (e: IllegalArgumentException) {
        println(e.message)
        return getValidMoney()
    }
}

private fun printPurchasedLottos(lottos: List<Lotto>) {
    lottos.forEach { lotto -> printSingleLotto(lotto) }
}

private fun printSingleLotto(lotto: Lotto) {
    val numbers = lotto.getNumbers()

    val formattedNumbers = numbers.sorted().joinToString(
        prefix = "[",
        separator = ", ",
        postfix = "]"
    )

    println(formattedNumbers)
}

private fun getValidWinningNumber(): Lotto {
    try {
        println("\n당첨 번호를 입력해 주세요.")
        val input = Console.readLine()
        return WinningNumberValidator.validate(input)

    } catch (e: IllegalArgumentException) {
        println(e.message)
        return getValidWinningNumber()
    }
}

private fun getValidBonusNumber(winningLotto: Lotto): Int {
    try {
        println("\n보너스 번호를 입력해 주세요.")
        val input = Console.readLine()
        return BonusNumberValidator.validate(input, winningLotto)

    } catch (e: IllegalArgumentException) {
        println(e.message)
        return getValidBonusNumber(winningLotto)
    }
}

private fun printStatistics(stats: Map<Rank, Int>, profitRate: Double) {
    println("\n당첨 통계")
    println("---")

    printRankDetails(stats)

    println("총 수익률은 ${profitRate}%입니다.")
}

private fun printRankDetails(stats: Map<Rank, Int>) {
    val ranksToPrint = listOf(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST)

    ranksToPrint.forEach { rank ->
        printSingleRank(stats, rank)
    }
}

private fun printSingleRank(stats: Map<Rank, Int>, rank: Rank) {
    val count = stats[rank] ?: 0

    val prize = String.format("%,d", rank.prizeMoney)
    val matchMessage = when (rank) {
        Rank.SECOND -> "5개 일치, 보너스 볼 일치"
        else -> "${rank.matchCount}개 일치"
    }

    println("${matchMessage} (${prize}원) - ${count}개")
}

fun main() {
    // TODO: 프로그램 구현
    val money = getValidMoney()
    val lottoCount = money / LOTTO_PRICE
    println("\n${lottoCount}개를 구매했습니다.")

    val myLottos = LottoPublisher.publish(lottoCount)
    printPurchasedLottos(myLottos)

    val winningLotto = getValidWinningNumber()
    val bonusNumber = getValidBonusNumber(winningLotto)

    val stats = LottoResultCalculator.calculateStatistics(myLottos, winningLotto, bonusNumber)
    val profitRate = LottoResultCalculator.calculateProfitRate(stats, money)
    printStatistics(stats, profitRate)
}
