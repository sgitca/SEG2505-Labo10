package seg2505.labo10;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;

import seg2505.labo10.databinding.FragmentChoiceBinding;

public class ChoiceFragment extends Fragment {

    private FragmentChoiceBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        binding = FragmentChoiceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonConfirmChoice.setOnClickListener(v -> {
            int selectedId = binding.radioGroupChoices.getCheckedRadioButtonId();
            if (selectedId != -1) {
                RadioButton selectedRadioButton = binding.radioGroupChoices.findViewById(selectedId);
                String choiceText = selectedRadioButton.getText().toString();
                String resultMessage = getString(R.string.choice_result_prefix) + choiceText;
                binding.textviewChoiceResult.setText(resultMessage);
                Snackbar.make(view, resultMessage, Snackbar.LENGTH_SHORT).show();
            } else {
                Snackbar.make(view, "Veuillez sélectionner une option", Snackbar.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
