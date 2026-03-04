package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class EventDetailsResponse {

		List<EventDetails> eventDetails;
		public List<EventDetails> getEventDetails() {
			return eventDetails;
		}

		public void setEventDetails(List<EventDetails> eventDetails) {
			this.eventDetails = eventDetails;
		}

		@Override
		public String toString() {
			return "EventDetailsResponse [eventDetails=" + eventDetails + "]";
		}
		

		
	
}
