import SwiftUI

struct WishlistRoot: View {
    @State private var vm = WishlistViewModel()
    @State private var showForm = false
    @State private var editing: Item?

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
                    onDelete: { vm.delete($0) }
                )
            }
        }
        .onChange(of: left, initial: true) { _, count in
            Reminder.schedule(left: count)
        }
    }
}
