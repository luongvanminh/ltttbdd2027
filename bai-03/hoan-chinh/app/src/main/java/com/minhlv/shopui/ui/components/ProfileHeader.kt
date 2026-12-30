package com.minhlv.shopui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun ProfileHeader(
    name: String,
    email: String,
    onEdit: () -> Unit,
    modifier: Modifier = Modifier
) {
    ConstraintLayout(modifier.fillMaxWidth().padding(16.dp)) {
        val (avatar, nameRef, emailRef, edit) = createRefs()

        Box(
            Modifier
                .size(64.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape)
                .constrainAs(avatar) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
        )
        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.constrainAs(nameRef) {
                top.linkTo(avatar.top)
                start.linkTo(avatar.end, 16.dp)
            }
        )
        Text(
            text = email,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.constrainAs(emailRef) {
                top.linkTo(nameRef.bottom, 4.dp)
                start.linkTo(nameRef.start)
            }
        )
        OutlinedButton(
            onClick = onEdit,
            modifier = Modifier.constrainAs(edit) {
                end.linkTo(parent.end)
                centerVerticallyTo(avatar)
            }
        ) { Text("Edit") }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileHeaderPreview() {
    MaterialTheme { ProfileHeader("Lương Văn Minh", "minh@example.com", onEdit = {}) }
}
