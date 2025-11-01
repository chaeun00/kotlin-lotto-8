package lotto

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class LottoPublisherTest {
    @Test
    fun `3000원으로 3장의 로또를 발행한다`() {
        val lottos = LottoPublisher.publish(3000)
        assertThat(lottos.size).isEqualTo(3)
    }

    @Test
    fun `8000원으로 8장의 로또를 발행한다`() {
        val lottos = LottoPublisher.publish(8000)
        assertThat(lottos.size).isEqualTo(8)
    }
}