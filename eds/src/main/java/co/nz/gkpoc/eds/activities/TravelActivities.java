package co.nz.gkpoc.eds.activities;

import co.nz.gkpoc.eds.dto.TravelRequest;
import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface TravelActivities {


    public void generateDocument(TravelRequest travelRequest);

    public void cancelDocument(TravelRequest travelRequest);

    public void deliverDocument(TravelRequest travelRequest);

    public void cancelDeliverDocument(TravelRequest travelRequest);

    public void archiveDocument(TravelRequest travelRequest);

    public void cancelArchiveDocument(TravelRequest travelRequest);

    public void cancelEDSDocument(TravelRequest travelRequest);

    public void confirmEDSDocument(TravelRequest travelRequest);
}
