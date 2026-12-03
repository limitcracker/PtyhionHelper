package com.johngift.vathmosapofoitisis;

import android.app.Activity;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
	
	private EditText editTextCurrentMO;
	private EditText editTextPassedCourses;
	private EditText editTextTotalCourses;
	private EditText editTextWantedMO;
	private ListView listViewResults;
	private android.widget.Button calculateButton;
	private ArrayAdapter<String> adapter;
	private final List<String> results = new ArrayList<String>();
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		editTextCurrentMO = (EditText)findViewById(R.id.currentmo_edittext);
		editTextPassedCourses = (EditText)findViewById(R.id.passed_edittext);
		editTextTotalCourses = (EditText)findViewById(R.id.total_edittext);
		editTextWantedMO = (EditText)findViewById(R.id.wanted_edittext);
		listViewResults = (ListView)findViewById(R.id.result_list);
		
		adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, results);
		listViewResults.setAdapter(adapter);
		
		calculateButton = (android.widget.Button)findViewById(R.id.calculate_button);
		calculateButton.setOnClickListener(new OnClickListener() {
			public void onClick(android.view.View v) {
				calculateMO();
			}
		});
		
	}
	
	private void calculateMO(){
		Double currentMO = readNumber(editTextCurrentMO);
		Double passedCourses = readNumber(editTextPassedCourses);
		Double totalCourses = readNumber(editTextTotalCourses);
		Double wantedMO = readNumber(editTextWantedMO);
		
		results.clear();
		
		if(currentMO == null || passedCourses == null || totalCourses == null || wantedMO == null){
			results.add("Fill in all four fields with numbers.");
			adapter.notifyDataSetChanged();
			return;
		}
		
		if(totalCourses.doubleValue() <= 0){
			results.add("Total Courses must be greater than 0.");
			adapter.notifyDataSetChanged();
			return;
		}
		
		int firstGrade = (int)Math.floor(wantedMO.doubleValue());
		if(firstGrade < 0){
			firstGrade = 0;
		}
		
		for(int i=firstGrade; i < 11; i++){
			double examinedMO = ((currentMO.doubleValue() * passedCourses.doubleValue()) + (i*(totalCourses.doubleValue() - passedCourses.doubleValue())))/totalCourses.doubleValue();
			
			if(examinedMO < wantedMO.doubleValue()){
				results.add("If you get "+ (totalCourses.doubleValue() - passedCourses.doubleValue()) + "-> " + i + "s it's not enough");
			}else{
				results.add("If you get "+ (totalCourses.doubleValue() - passedCourses.doubleValue()) + "-> " + i + "s you 'll graduate with " + examinedMO);
			}
		}
		
		if(results.isEmpty()){
			results.add("No grade between the wanted MO and 10 is possible.");
		}
		
		adapter.notifyDataSetChanged();
	}
	
	private Double readNumber(EditText field){
		String text = field.getText().toString().trim();
		if(text.length() == 0){
			return null;
		}
		try{
			return Double.valueOf(text);
		}catch(NumberFormatException e){
			return null;
		}
	}

}
