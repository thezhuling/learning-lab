<template>
    <div class="goods-list">
        <div class="goods-item">
            <img src="../../images/max.png" alt="">
            <h1 class="phone-title">Apple iPhone XS Max(A2104)256GB深空灰色</h1>
            <div class="phone-info">
                <p class="phone-price">
                    <span class="now">$1000</span>
                    <span class="old">$999</span>
                </p>
                <p class="cell">
                    <span>热卖中</span>
                    <span>剩60件</span>
                </p>
            </div>
        </div>

        <div class="goods-item">
            <img src="../../images/max.png" alt="">
            <h1 class="phone-title">Apple iPhone XS Max(A2104)256GB深空灰色</h1>
            <div class="phone-info">
                <p class="phone-price">
                    <span class="now">$1000</span>
                    <span class="old">$999</span>
                </p>
                <p class="cell">
                    <span>热卖中</span>
                    <span>剩60件</span>
                </p>
            </div>
        </div>

        <div class="goods-item">
            <img src="../../images/max.png" alt="">
            <h1 class="phone-title">Apple iPhone XS Max(A2104)256GB深空灰色</h1>
            <div class="phone-info">
                <p class="phone-price">
                    <span class="now">$1000</span>
                    <span class="old">$999</span>
                </p>
                <p class="cell">
                    <span>热卖中</span>
                    <span>剩60件</span>
                </p>
            </div>
        </div>
    </div>
</template>

<script>
export default {
    
}
</script>

<style lang="css" scoped>
    .goods-list {
        display: flex;
        flex-wrap: wrap;
        padding: 6px;
        justify-content: space-between;
    }
    .goods-item {
        width: 49%;
        border: 1px solid #ccc;
        box-shadow: 0 0 8px #ccc;
        margin: 4px 0;
        padding: 2px;
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        min-height: 262px;
    }

    .goods-item img {
        width: 100%;
    }

    .phone-title {
        font-size: 13px;
    }

    .phone-info {
        background-color: #ddd;
    }
    .phone-info p {
        margin: 0;
        padding: 5px;
        font-size: 12px;
    }

    .now {
        color: darkcyan;
        font-weight: bold;
    }

    .old {
        text-decoration: line-through;
        font-size: 12px;
        margin-left: 10px;
    }

    .cell {
        display: flex;
        justify-content: space-between;
        font-size: 12px;
    }
</style>