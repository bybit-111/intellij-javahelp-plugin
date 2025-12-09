package com.plugin.javahelp;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.PlatformDataKeys;
import com.intellij.openapi.editor.Editor;
import com.intellij.ide.BrowserUtil;

public class JavaDocSearchAction extends AnAction {

    @Override
    public void actionPerformed(AnActionEvent event) {
        Editor editor = event.getData(PlatformDataKeys.EDITOR);
        if (editor == null) return;

        String selectedText = editor.getSelectionModel().getSelectedText();
        if (selectedText == null) {
            return;
        }

        String query = selectedText.trim().replace(' ', '+');
        String url = "https://stackoverflow.com/search?q="+ "jawa " + query;

        BrowserUtil.browse(url);
    }

    @Override
    public boolean isDumbAware() {
        return true;
    }
}