package lotto

import kotlin.math.roundToLong

object LottoResultCalculator {
    fun calculateRank(myLotto: Lotto, winningLotto: Lotto, bonusNumber: Int): Rank {
        val matchCount = myLotto.getMatchCount(winningLotto)
        val hasBonus = myLotto.contains(bonusNumber)

        return Rank.of(matchCount, hasBonus)
    }

    fun calculateStatistics(myLottos: List<Lotto>, winningLotto: Lotto, bonusNumber: Int): Map<Rank, Int> {
        val ranks = myLottos.map { calculateRank( it, winningLotto, bonusNumber ) }
        val stats = ranks.groupingBy { it }.eachCount()
        val allRanksMap = Rank.values().associateWith { 0 }

        return allRanksMap + stats
    }

    fun calculateProfitRate(stats: Map<Rank, Int>, inputMoney: Int): Double {
        var totalPrize = 0L
        stats.forEach { (rank, count) ->
            totalPrize += rank.prizeMoney * count
        }

        val profitRate = (totalPrize.toDouble() / inputMoney.toDouble()) * 100.0

        return (profitRate * 10).roundToLong() / 10.0
    }
}