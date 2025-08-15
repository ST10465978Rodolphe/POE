public class TvShowsAppModel {
     public String identifier;
     public String name;
     public String ageLimit;
     public String numberOfEpisodes;

     public TvShowsAppModel(String identifier, String name, String ageLimit, String numberOfEpisodes) {
          this.identifier = identifier;
          this.name = name;
          this.ageLimit = ageLimit;
          this.numberOfEpisodes = numberOfEpisodes;
     }

     public String getIdentifier() { return identifier; }
     public String getName() { return name; }
     public String getAgeLimit() { return ageLimit; }
     public String getNumberOfEpisodes() { return numberOfEpisodes; }

     public void setName(String name) { this.name = name; }
     public void setAgeLimit(String ageLimit) { this.ageLimit = ageLimit; }
     public void setNumberOfEpisodes(String numberOfEpisodes) { this.numberOfEpisodes = numberOfEpisodes; }
}
