package com.mnesa.obfuscation.location;


import com.mnesa.masking_lib.mask.MaskField;
import com.mnesa.masking_lib.mask.MaskFields;
import com.mnesa.masking_lib.mask.MaskType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@MaskFields({@MaskField(name = "zipcode",type = MaskType.PARTIAL,showFirst = 2,showLast = 2)})
public class Location {
    private String street;
    private String zipcode;
    private String city;
}
