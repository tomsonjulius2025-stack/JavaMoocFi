import java.util.ArrayList;

public class ExerciseManagement {
    private ArrayList<Exercise> exercises;
    
    public ExerciseManagement(){
        this.exercises = new ArrayList<>();
    }
    
    public ArrayList<String> exerciseList(){
       ArrayList<String> list = new ArrayList<>();
       for (int i = 0; i < this.exercises.size(); i++){
           list.add(this.exercises.get(i).getName());
       }
       return list;
    }

    public void add(String exercisea){
        this.exercises.add(new Exercise(exercisea));
    }
    
    public void markAsCompleted(String exercisea){
        for (int i = 0; i < this.exercises.size(); i++){
            if(this.exercises.get(i).getName().equals(exercisea)){
                this.exercises.get(i).setCompleted(true);
            }
        }
    }
    
    public boolean isCompleted(String exercise){
        for (int i = 0; i < this.exercises.size(); i++){
            if(this.exercises.get(i).getName().equals(exercise)){
                // FIXED: Returns the actual object status
                return this.exercises.get(i).isCompleted(); 
            }
        }
        return false;
    }
}
