USE [schoolmanager]
GO

IF OBJECT_ID('dbo.grade_scales', 'U') IS NULL
BEGIN
    CREATE TABLE [dbo].[grade_scales](
        [id] [uniqueidentifier] NOT NULL DEFAULT NEWID(),
        [scale_code] [varchar](10) NULL,
        [min_score] [decimal](4, 2) NULL,
        [max_score] [decimal](4, 2) NULL,
        [letter_grade] [varchar](2) NULL,
        [gpa_value] [decimal](3, 2) NULL,
        [is_pass] [bit] NULL,
        [is_active] [bit] NULL DEFAULT 1,
        [created_at] [datetime2](7) NULL DEFAULT SYSDATETIME(),
        [updated_at] [datetime2](7) NULL,
        [created_by] [uniqueidentifier] NULL,
        [updated_by] [uniqueidentifier] NULL,
        [deleted_at] [datetime2](7) NULL,
        [deleted_by] [uniqueidentifier] NULL,
    PRIMARY KEY CLUSTERED
    (
        [id] ASC
    ) WITH (
        PAD_INDEX = OFF,
        STATISTICS_NORECOMPUTE = OFF,
        IGNORE_DUP_KEY = OFF,
        ALLOW_ROW_LOCKS = ON,
        ALLOW_PAGE_LOCKS = ON,
        OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF
    ) ON [PRIMARY]
    ) ON [PRIMARY]
END
GO

IF NOT EXISTS (SELECT 1 FROM [dbo].[grade_scales])
BEGIN
    INSERT INTO [dbo].[grade_scales]
        ([id], [scale_code], [min_score], [max_score], [letter_grade], [gpa_value], [is_pass], [is_active], [created_at])
    VALUES
        (NEWID(), 'A+', 9.00, 10.00, 'A+', 4.00, 1, 1, SYSDATETIME()),
        (NEWID(), 'A', 8.50, 8.99, 'A', 3.70, 1, 1, SYSDATETIME()),
        (NEWID(), 'B+', 8.00, 8.49, 'B+', 3.50, 1, 1, SYSDATETIME()),
        (NEWID(), 'B', 7.00, 7.99, 'B', 3.00, 1, 1, SYSDATETIME()),
        (NEWID(), 'C+', 6.50, 6.99, 'C+', 2.50, 1, 1, SYSDATETIME()),
        (NEWID(), 'C', 5.50, 6.49, 'C', 2.00, 1, 1, SYSDATETIME()),
        (NEWID(), 'D+', 5.00, 5.49, 'D+', 1.50, 1, 1, SYSDATETIME()),
        (NEWID(), 'D', 4.00, 4.99, 'D', 1.00, 1, 1, SYSDATETIME()),
        (NEWID(), 'F', 0.00, 3.99, 'F', 0.00, 0, 1, SYSDATETIME())
END
GO
