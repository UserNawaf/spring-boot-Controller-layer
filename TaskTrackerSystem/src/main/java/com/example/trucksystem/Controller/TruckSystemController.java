package com.example.trucksystem.Controller;
import com.example.trucksystem.Api.ApiResponse;
import com.example.trucksystem.Model.TruckSystem;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/TruckSystem")
public class TruckSystemController {


    ArrayList<TruckSystem> ts = new ArrayList<>();


    @GetMapping("/get")

    public ArrayList<TruckSystem> getTruckSystem() {
        return ts;
    }


    @PostMapping("/post")

    public ApiResponse addTruckSystem(@RequestBody TruckSystem truckSystem) {
        ts.add(truckSystem);
        return new ApiResponse("Add new truck ");

    }

    @PutMapping("/put/{index}")

    public ApiResponse updateTruckSystem(@PathVariable int index, @RequestBody TruckSystem truckSystem) {
        ts.set(index, truckSystem);

        return new ApiResponse("Updtade truck");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse DetelteTruckSystem(@PathVariable int index) {
        ts.remove(index);
        return new ApiResponse("Delete truck");
    }


    @PutMapping("/change/{id}/{stauts}")

    public ApiResponse ChangeTruckSystem(@PathVariable String id,
        @PathVariable boolean stauts)
        {
            for (TruckSystem truckSystem : ts)
            {
                if (truckSystem.getId().equals(id))
                {
                    truckSystem.setStauts(stauts);
                }
            }

            return new ApiResponse("Task not found");
        }


    @GetMapping("/get/{title}")
    public  TruckSystem SerachTruckSystem(@PathVariable String title)
    {
        for(TruckSystem  truckSystem : ts)
        {
            if(truckSystem.getTitle().equals(title));
            return truckSystem;

        }
        return null;
    }


}



