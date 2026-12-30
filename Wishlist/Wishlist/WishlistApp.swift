import SwiftUI

@main
struct WishlistApp: App {
    @UIApplicationDelegateAdaptor(AppDelegate.self) private var delegate

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
        .backgroundTask(.appRefresh(Uploader.taskId)) {
            await Uploader.upload()
        }
    }
}
