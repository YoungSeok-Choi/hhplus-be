package io.hhplus.tdd.point

import io.hhplus.tdd.database.PointHistoryTable
import io.hhplus.tdd.database.UserPointTable
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class PointService {

    private var userPointTable: UserPointTable
    private var pointHistoryTable: PointHistoryTable

    @Autowired
    constructor(userPointTable: UserPointTable, pointHistoryTable: PointHistoryTable) {
        this.userPointTable = userPointTable
        this.pointHistoryTable = pointHistoryTable
    }

    fun getPointByUserId(userId: Long): UserPoint {
        return this.userPointTable.selectById(userId)
    }

    fun getPointUsageHistoriesByUserId(userId: Long): List<PointHistory> {
        return this.pointHistoryTable.selectAllByUserId(userId)
    }

    fun usePoint(userId: Long, amount: Long): Unit {
        var pointByUser = this.userPointTable.selectById(userId)
        var now = System.currentTimeMillis()

        if (amount <= 0) {
            throw IllegalArgumentException("amount must be positive")
        }

        if (pointByUser.point < amount) {
            throw IllegalArgumentException("cannot use more than remain point")
        }

        var remainPoint = pointByUser.point - amount

        this.pointHistoryTable.insert(userId, amount, TransactionType.USE, now)

        this.userPointTable.insertOrUpdate(userId, remainPoint)
    }

    fun refillPoint(userId: Long, amount: Long): Boolean {

        if (amount <= 0L) {
            throw IllegalArgumentException("cannot refill zero point")
        }

        var now = System.currentTimeMillis()
        var previousUserPoint = this.userPointTable.selectById(userId)
        var nextUserPoint = previousUserPoint.point + amount

        this.pointHistoryTable.insert(userId, amount, TransactionType.CHARGE, now)
        this.userPointTable.insertOrUpdate(userId, nextUserPoint)

        return nextUserPoint != amount
    }
}
