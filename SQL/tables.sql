use cs3380;

-- Nation table
CREATE TABLE Nation (
    NationID INT PRIMARY KEY,
    CountryName VARCHAR(100) NOT NULL
);

-- League table
CREATE TABLE League (
    LeagueID INT PRIMARY KEY,
    LeagueName VARCHAR(100) NOT NULL,
    LeagueRank INT
);

-- Club table
CREATE TABLE Club (
    ClubID INT PRIMARY KEY,
    ClubName VARCHAR(100) NOT NULL,
    LeagueID INT,
    FOREIGN KEY (LeagueID) REFERENCES League(LeagueID)
);

-- Player table
CREATE TABLE Player (
    PlayerID INT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    DOB DATE,
    Height DECIMAL(5,2),
    Weight DECIMAL(5,2),
    PreferredFoot VARCHAR(10),
    InternationalReputation INT,
    SkillMoves INT,
    WeakFootRating INT,
    NationID INT,
    ClubID INT NULL,
    FOREIGN KEY (NationID) REFERENCES Nation(NationID),
    FOREIGN KEY (ClubID) REFERENCES Club(ClubID)
);

-- Position table
CREATE TABLE Position (
    PositionID INT PRIMARY KEY,
    PosName VARCHAR(50) NOT NULL
);

-- Relationship: Player ↔ Position (many-to-many)
CREATE TABLE PlaysThis (
    PlayerID INT,
    PositionID INT,
    PRIMARY KEY (PlayerID, PositionID),
    FOREIGN KEY (PlayerID) REFERENCES Player(PlayerID),
    FOREIGN KEY (PositionID) REFERENCES Position(PositionID)
);

-- Contract table
CREATE TABLE Contract (
    PlayerID INT,
    ClubID INT,
    JoinDate DATE,
    ValidUntil DATE,
    ReleaseClause DECIMAL(12,2),
    TeamJerseyNum INT,
    PRIMARY KEY (PlayerID, ClubID),
    FOREIGN KEY (PlayerID) REFERENCES Player(PlayerID),
    FOREIGN KEY (ClubID) REFERENCES Club(ClubID)
);

-- Stat Category table
CREATE TABLE StatCategory (
    StatCateID INT PRIMARY KEY,
    CategoryName VARCHAR(100) NOT NULL
);

-- Stat table
CREATE TABLE Stat (
    StatID INT PRIMARY KEY,
    StatName VARCHAR(100) NOT NULL,
    StatCateID INT,
    FOREIGN KEY (StatCateID) REFERENCES StatCategory(StatCateID)
);

-- Relationship: Player ↔ Stat (many-to-many)
CREATE TABLE PlayerStat (
    PlayerID INT,
    StatID INT,
    Value INT NOT NULL,
    PRIMARY KEY (PlayerID, StatID),
    FOREIGN KEY (PlayerID) REFERENCES Player(PlayerID),
    FOREIGN KEY (StatID) REFERENCES Stat(StatID)
);

-- Trait table
CREATE TABLE Trait (
    TraitID INT PRIMARY KEY,
    TraitName VARCHAR(100) NOT NULL
);

-- Relationship: Player ↔ Trait (many-to-many)
CREATE TABLE PlayerTrait (
    PlayerID INT,
    TraitID INT,
    PRIMARY KEY (PlayerID, TraitID),
    FOREIGN KEY (PlayerID) REFERENCES Player(PlayerID),
    FOREIGN KEY (TraitID) REFERENCES Trait(TraitID)
);