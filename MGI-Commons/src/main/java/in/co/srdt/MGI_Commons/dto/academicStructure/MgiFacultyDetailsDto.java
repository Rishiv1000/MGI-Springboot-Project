package in.co.srdt.MGI_Commons.dto.academicStructure;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiFacultyDetailsDto  extends CreatedAndUpdatedDto {
    private Long mgiFacultyDetailsId;
    private String userDetailsId;
    private String description;

    public Long getMgiFacultyDetailsId() {
        return mgiFacultyDetailsId;
    }

    public void setMgiFacultyDetailsId(Long mgiFacultyDetailsId) {
        this.mgiFacultyDetailsId = mgiFacultyDetailsId;
    }

    public String getUserDetailsId() {
        return userDetailsId;
    }

    public void setUserDetailsId(String userDetailsId) {
        this.userDetailsId = userDetailsId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}