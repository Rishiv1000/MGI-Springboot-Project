package in.co.srdt.MGI_Commons.dto.academicStructure;

public record MgiProgramDetailsDto (

        Long mgiProgramDetailsId,
        String name,
        String acadYear,
        Boolean isActive,
        String createdBy,
        String updatedBy,
        Long mgiCareerDetailsId
){ }
