package observer;

import dto.RepairOrderDTO;

/**
 * Interface RepairOrderObserver, when a repairorder is updated method is invoked.
 */
public interface RepairOrderObserver {
    /**
     * Invoked when repairorder is updated.
     * 
     * @param repairOrderDTO The repairorder that was updated.
     */

    void repairOrderUpdated(RepairOrderDTO repairOrderDTO);
}
