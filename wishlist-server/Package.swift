// swift-tools-version: 6.0
import PackageDescription

let package = Package(
    name: "wishlist-server",
    platforms: [.macOS(.v13)],
    dependencies: [
        .package(url: "https://github.com/vapor/vapor.git", from: "4.122.4")
    ],
    targets: [
        .executableTarget(
            name: "WishlistServer",
            dependencies: [
                .product(name: "Vapor", package: "vapor")
            ]
        )
    ]
)
