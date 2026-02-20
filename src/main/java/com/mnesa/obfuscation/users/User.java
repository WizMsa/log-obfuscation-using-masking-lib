package com.mnesa.obfuscation.users;

import com.mnesa.masking_lib.mask.MaskField;
import com.mnesa.masking_lib.mask.MaskFields;
import com.mnesa.masking_lib.mask.MaskType;
import com.mnesa.obfuscation.location.Location;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@MaskFields(
        {@MaskField(name = "msisdn",type = MaskType.PARTIAL,showFirst = 2,showLast = 2),
        @MaskField(name = "password",type = MaskType.PARTIAL,showFirst = 2,showLast = 2),
        @MaskField(name = "email",type = MaskType.PARTIAL,showFirst = 2,showLast = 2)})
public class User {
    private String name;
    private String msisdn;
    private String email;
    private String password;
    private Location location;
}
