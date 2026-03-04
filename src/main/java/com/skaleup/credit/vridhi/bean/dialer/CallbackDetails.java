package com.skaleup.credit.vridhi.bean.dialer;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CallbackDetails {

	@JsonProperty("uuid")
	private String uuid;

	@JsonProperty("call_to_number")
	private String callToNumber;

	@JsonProperty("caller_id_number")
	private String callerIdNumber;

	@JsonProperty("start_stamp")
	private String startStamp;

	@JsonProperty("answer_stamp")
	private String answerStamp;

	@JsonProperty("end_stamp")
	private String endStamp;

	@JsonProperty("hangup_cause")
	private String hangupCause;

	@JsonProperty("billsec")
	private String billSec;

	@JsonProperty("digits_dialed")
	private String digitsDialed;

	@JsonProperty("direction")
	private String direction;

	@JsonProperty("duration")
	private String duration;

	@JsonProperty("answered_agent")
	private AnsweredAgent answeredAgent;

	@JsonProperty("answered_agent_name")
	private String answeredAgentName;

	@JsonProperty("answered_agent_number")
	private String answeredAgentNumber;

	@JsonProperty("missed_agent")
	private String missedAgent;

	@JsonProperty("call_flow")
	private List<CallFlow> callFlow;

	@JsonProperty("broadcast_lead_fields")
	private String broadcastLeadFields;

	@JsonProperty("recording_url")
	private String recordingUrl;

	@JsonProperty("call_status")
	private String callStatus;

	@JsonProperty("call_id")
	private String callId;

	@JsonProperty("outbound_sec")
	private String outboundSec;

	@JsonProperty("agent_ring_time")
	private String agentRingTime;

	@JsonProperty("agent_transfer_ring_time")
	private String agentTransferRingTime;

	@JsonProperty("billing_circle")
	private BillingCircle billingCircle;

	@JsonProperty("call_connected")
	private String callConnected;

	@JsonProperty("aws_call_recording_identifier")
	private String awsCallRecordingIdentifier;

	@JsonProperty("customer_no_with_prefix")
	private String customerNoWithPrefix;

	@JsonProperty("campaign_name")
	private String campaignName;

	@JsonProperty("campaign_id")
	private String campaignId;

	@JsonProperty("customer_ring_time")
	private String customerRingTime;

	@JsonProperty("reason_key")
	private String reasonKey;

	@JsonProperty("custom_identifier")
	private String customIdentifier;

	@JsonProperty("get_call_id")
	private String getCallId;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getCallToNumber() {
		return callToNumber;
	}

	public void setCallToNumber(String callToNumber) {
		this.callToNumber = callToNumber;
	}

	public String getCallerIdNumber() {
		return callerIdNumber;
	}

	public void setCallerIdNumber(String callerIdNumber) {
		this.callerIdNumber = callerIdNumber;
	}

	public String getStartStamp() {
		return startStamp;
	}

	public void setStartStamp(String startStamp) {
		this.startStamp = startStamp;
	}

	public String getAnswerStamp() {
		return answerStamp;
	}

	public void setAnswerStamp(String answerStamp) {
		this.answerStamp = answerStamp;
	}

	public String getEndStamp() {
		return endStamp;
	}

	public void setEndStamp(String endStamp) {
		this.endStamp = endStamp;
	}

	public String getHangupCause() {
		return hangupCause;
	}

	public void setHangupCause(String hangupCause) {
		this.hangupCause = hangupCause;
	}

	public String getBillSec() {
		return billSec;
	}

	public void setBillSec(String billSec) {
		this.billSec = billSec;
	}

	public String getDigitsDialed() {
		return digitsDialed;
	}

	public void setDigitsDialed(String digitsDialed) {
		this.digitsDialed = digitsDialed;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public AnsweredAgent getAnsweredAgent() {
		return answeredAgent;
	}

	public void setAnsweredAgent(AnsweredAgent answeredAgent) {
		this.answeredAgent = answeredAgent;
	}

	public String getAnsweredAgentName() {
		return answeredAgentName;
	}

	public void setAnsweredAgentName(String answeredAgentName) {
		this.answeredAgentName = answeredAgentName;
	}

	public String getAnsweredAgentNumber() {
		return answeredAgentNumber;
	}

	public void setAnsweredAgentNumber(String answeredAgentNumber) {
		this.answeredAgentNumber = answeredAgentNumber;
	}

	public String getMissedAgent() {
		return missedAgent;
	}

	public void setMissedAgent(String missedAgent) {
		this.missedAgent = missedAgent;
	}

	public List<CallFlow> getCallFlow() {
		return callFlow;
	}

	public void setCallFlow(List<CallFlow> callFlow) {
		this.callFlow = callFlow;
	}

	public String getBroadcastLeadFields() {
		return broadcastLeadFields;
	}

	public void setBroadcastLeadFields(String broadcastLeadFields) {
		this.broadcastLeadFields = broadcastLeadFields;
	}

	public String getRecordingUrl() {
		return recordingUrl;
	}

	public void setRecordingUrl(String recordingUrl) {
		this.recordingUrl = recordingUrl;
	}

	public String getCallStatus() {
		return callStatus;
	}

	public void setCallStatus(String callStatus) {
		this.callStatus = callStatus;
	}

	public String getCallId() {
		return callId;
	}

	public void setCallId(String callId) {
		this.callId = callId;
	}

	public String getOutboundSec() {
		return outboundSec;
	}

	public void setOutboundSec(String outboundSec) {
		this.outboundSec = outboundSec;
	}

	public String getAgentRingTime() {
		return agentRingTime;
	}

	public void setAgentRingTime(String agentRingTime) {
		this.agentRingTime = agentRingTime;
	}

	public String getAgentTransferRingTime() {
		return agentTransferRingTime;
	}

	public void setAgentTransferRingTime(String agentTransferRingTime) {
		this.agentTransferRingTime = agentTransferRingTime;
	}

	public BillingCircle getBillingCircle() {
		return billingCircle;
	}

	public void setBillingCircle(BillingCircle billingCircle) {
		this.billingCircle = billingCircle;
	}

	public String getCallConnected() {
		return callConnected;
	}

	public void setCallConnected(String callConnected) {
		this.callConnected = callConnected;
	}

	public String getAwsCallRecordingIdentifier() {
		return awsCallRecordingIdentifier;
	}

	public void setAwsCallRecordingIdentifier(String awsCallRecordingIdentifier) {
		this.awsCallRecordingIdentifier = awsCallRecordingIdentifier;
	}

	public String getCustomerNoWithPrefix() {
		return customerNoWithPrefix;
	}

	public void setCustomerNoWithPrefix(String customerNoWithPrefix) {
		this.customerNoWithPrefix = customerNoWithPrefix;
	}

	public String getCampaignName() {
		return campaignName;
	}

	public void setCampaignName(String campaignName) {
		this.campaignName = campaignName;
	}

	public String getCampaignId() {
		return campaignId;
	}

	public void setCampaignId(String campaignId) {
		this.campaignId = campaignId;
	}

	public String getCustomerRingTime() {
		return customerRingTime;
	}

	public void setCustomerRingTime(String customerRingTime) {
		this.customerRingTime = customerRingTime;
	}

	public String getReasonKey() {
		return reasonKey;
	}

	public void setReasonKey(String reasonKey) {
		this.reasonKey = reasonKey;
	}

	public String getCustomIdentifier() {
		return customIdentifier;
	}

	public void setCustomIdentifier(String customIdentifier) {
		this.customIdentifier = customIdentifier;
	}

	public String getGetCallId() {
		return getCallId;
	}

	public void setGetCallId(String getCallId) {
		this.getCallId = getCallId;
	}

}
