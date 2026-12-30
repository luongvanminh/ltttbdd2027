import SwiftUI

struct WishlistRoot: View {
    @State private var vm = WishlistViewModel()
    @State private var showForm = false
    @State private var editing: Item?
    @State private var client = PushClient()
    @AppStorage(Settings.pushKey) private var push = false
    @Environment(\.scenePhase) private var phase

    private var left: Int { vm.items.filter { !$0.bought }.count }

    var body: some View {
        Group {
            if showForm {
                ItemForm(
                    initial: editing,
                    onSave: { name, price, note in
                        vm.upsert(
                            Item(
                                id: editing?.id ?? vm.nextId(),
                                name: name, price: price, note: note,
                                bought: editing?.bought ?? false
                            )
                        )
                        Tracker.log(editing == nil ? "add_item" : "edit_item")
                        showForm = false
                    },
                    onCancel: { showForm = false }
                )
            } else {
                WishlistScreen(
                    items: vm.items,
                    onAdd: { editing = nil; showForm = true },
                    onEdit: { editing = $0; showForm = true },
                    onToggle: { vm.toggleBought($0) },
                    onDelete: { Tracker.log("delete_item"); vm.delete($0) }
                )
            }
        }
        .onChange(of: left, initial: true) { _, count in
            Reminder.schedule(left: count)
        }
        // Chỉ giữ kết nối khi công tắc đang bật và app đang ở trên màn hình
        .onChange(of: push && phase == .active, initial: true) { _, on in
            if on { client.connect() } else { client.close() }
        }
        .onChange(of: phase, initial: true) { _, now in
            if now == .active { Task { await Uploader.upload() } }
            if now == .background { Uploader.scheduleBackground() }
        }
        .onChange(of: showForm, initial: true) { _, form in
            Tracker.log("screen_view", form ? "form" : "list")
        }
    }
}
