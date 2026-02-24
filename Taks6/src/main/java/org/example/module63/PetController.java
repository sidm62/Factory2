package org.example.module63;

public class PetController {
        private  Pet pet;

        public PetController(Pet pet) {
            this.pet = pet;
        }
        public void updatePetPosition(double mouseX, double mouseY) {
            pet.moveTowards(mouseX, mouseY);

        }

}
