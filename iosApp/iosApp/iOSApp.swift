import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    init() {
        DiRootKt.doInitKoin { _ in }
    }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
