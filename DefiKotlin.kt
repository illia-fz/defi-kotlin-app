import org.web3j.protocol.Web3j
import org.web3j.protocol.http.HttpService

fun main() {
    val web3 = Web3j.build(HttpService("https://mainnet.infura.io/v3/YOUR-INFURA-PROJECT-ID"))
    val clientVersion = web3.web3ClientVersion().send().web3ClientVersion
    println("Connected to Ethereum network")
    println("Client version: $clientVersion")
}
