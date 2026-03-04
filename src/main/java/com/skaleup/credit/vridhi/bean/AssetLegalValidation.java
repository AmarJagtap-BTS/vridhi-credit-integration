package com.skaleup.credit.vridhi.bean;

import java.util.List;

public class AssetLegalValidation {
	public List<LegalOwner> legal_owners;
	public LegalAssetBoundary legal_asset_boundary;

	public List<LegalOwner> getLegal_owners() {
		return legal_owners;
	}

	public void setLegal_owners(List<LegalOwner> legal_owners) {
		this.legal_owners = legal_owners;
	}

	public LegalAssetBoundary getLegal_asset_boundary() {
		return legal_asset_boundary;
	}

	public void setLegal_asset_boundary(LegalAssetBoundary legal_asset_boundary) {
		this.legal_asset_boundary = legal_asset_boundary;
	}

	@Override
	public String toString() {
		return "AssetLegalValidation [legal_owners=" + legal_owners + ", legal_asset_boundary=" + legal_asset_boundary
				+ "]";
	}
}