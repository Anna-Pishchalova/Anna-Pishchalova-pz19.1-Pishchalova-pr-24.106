package com.example.pr_24106_pa_19;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class InputDialogFragment extends DialogFragment {

    private EditText editTextInput;
    private InputDialogListener listener;

    public interface InputDialogListener {
        void onDataReceived(String inputText);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (InputDialogListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context + " должен реализовать InputDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_input, null);

        editTextInput = view.findViewById(R.id.editTextDialogInput);
        Bundle args = getArguments();
        if (args != null) {
            String existingText = args.getString("existingText", "");
            editTextInput.setText(existingText);
        }

        builder.setView(view)
                .setTitle("Введите данные")
                .setPositiveButton("OK", (dialog, which) -> {
                    String inputText = editTextInput.getText().toString();
                    listener.onDataReceived(inputText);
                })
                .setNegativeButton("Отмена", (dialog, which) -> dialog.cancel());

        return builder.create();
    }
}