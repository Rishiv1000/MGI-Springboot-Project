package in.co.srdt.MGI_Commons.dto.academicStructure;

public record MgiCareerDetailsDto (

        Long mgiCareerDetailsId,
        String name,
        String description,
        Boolean isActive,
        String createdBy,
        String updatedBy
){ }
