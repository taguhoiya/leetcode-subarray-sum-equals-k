// const c = {edges: []}
// const b = {edges: [{to: c, cost: 3}]}
// const a = {edges: [{to: b, cost: 2}, {to: c, cost: 8}]}
// const nodes = [a, b, c]
// main(nodes) // 5 (a → b → c)


// 今いる頂点の隣を全部調べる。 始点から今いる頂点までの距離に辺のコストを足して、隣の頂点に記録されている距離より小さければ更新する。
// 未訪問の頂点を全体で見渡す。 記録済みの「始点からの暫定距離」を比べて、一番小さい頂点を次の訪問先に選ぶ。
function main(nodes) {

    // a --2--> b --3--> c
    // |                 ^
    // +--------8--------+
    //

    const start = nodes[0]
    // 訪問済みの頂点を記録
    const visited = new Set()
    const routesFromStart = new Map()
     // 始点からの距離の記録

    routesFromStart.set(start, {distance: 0})
    for(const n of nodes) {
        if(n != start) {
            // スタート以外の全ての頂点に無限大を代入
            routesFromStart.set(n, {distance: Number.MAX_VALUE})
        }
    }
    let current = start
    let routes = new Map()
    while(current != null) {
        visited.add(current)
        for(const edge of current.edges) {
            // その頂点から隣り合う頂点の最短距離を計算して、計算済みの値より低ければ更新
            // 1st: a -> b | (2+0 < ♾️(b.distance)) -> {b -> {distance: 2+0} | routesFromStart: {b,2}
            // 2nd: a -> c | (8+0 < ♾️(c.distance)) -> {c -> {distance: 8+0} | routesFromStart: {b,2},{c,8}
            // routes {a,b} -> {a,c}
            if(edge.cost + routesFromStart.get(current).distance < routesFromStart.get(edge.to).distance) {
                routesFromStart.set(edge.to, {distance: edge.cost + routesFromStart.get(current).distance})
                routes.set(current, edge.to)
            }
        }


        // 次に訪問する頂点を選ぶため、未訪問の頂点を調べながら始点からの暫定距離の最小値を記録する。
        // まだ候補がないので、経路が見つかった頂点を最初の候補にできるよう Number.MAX_VALUE（無限大の代わり）で初期化する。
        let cheapestNodeDistance = Number.MAX_VALUE
        current = null
        // 訪問してない最短距離を計算済みの頂点の中から最小の頂点を選ぶ

        for (const city of routesFromStart.keys()) {
            // ♾️ > 2 -> 2(cheapestNodeDistance), current = b
            // 2 > 8 は false なので、current は b のまま
            if(!visited.has(city) && cheapestNodeDistance > routesFromStart.get(city).distance){
                cheapestNodeDistance = routesFromStart.get(city).distance
                current = city
            }
        }
    }
    return routesFromStart.get(nodes[nodes.length - 1]).distance
}
