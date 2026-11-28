//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    int[] marks = {66,72,80,59,62};

    double total = 0;
    for(int x = 0; x < marks.length;x++){

        total += marks[x];
    }

    double average = total / marks.length;

    System.out.println("Average: "+average);

    int max = marks[0];

    for(int x = 0; x < marks.length;x++){

        if(marks[x] > max){

            max = marks[x];
        }
    }

    System.out.println("Highest mark: "+max);

    int lowest = marks[0];

    for(int x = 0; x < marks.length;x++){

        if(marks[x] < lowest){

            lowest = marks[x];
        }
    }

    System.out.println("Lowest mark: "+lowest);

    int countPassed = 0;
    for(int x = 0; x < marks.length;x++){

        if(marks[x] >= 50){

            countPassed++;
        }

    }

    System.out.println("Students passed:"+countPassed);

    int highest = marks[0];
    int secondHighest = marks[0];

    for(int x = 1; x < marks.length;x++){

        if(marks[x] > highest){

            secondHighest = highest;
            highest = marks[x];

        }else if(marks[x] > secondHighest && marks[x] < highest){

            secondHighest = marks[x];
        }
    }

    System.out.println("Highest mark: " + highest);
    System.out.println("Second highest mark: " + secondHighest);
}
